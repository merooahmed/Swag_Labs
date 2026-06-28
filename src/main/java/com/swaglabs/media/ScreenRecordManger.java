package com.swaglabs.media;

import com.automation.remarks.video.RecorderFactory;
import com.automation.remarks.video.recorder.IVideoRecorder;
import com.automation.remarks.video.recorder.VideoRecorder;
import com.swaglabs.utils.dataReader.PropertyReader;
import com.swaglabs.utils.logs.LogsManger;
import ws.schild.jave.Encoder;
import ws.schild.jave.MultimediaObject;
import ws.schild.jave.encode.AudioAttributes;
import ws.schild.jave.encode.EncodingAttributes;
import ws.schild.jave.encode.VideoAttributes;

import java.io.File;

public class ScreenRecordManger {
    public  static final String RECORDING_PATH="test-output/recordings/";
    private static final ThreadLocal<IVideoRecorder> recorder = new ThreadLocal<>();
    public static void stopRecording(String testMethodName) {
        try {
            if (recorder.get() != null) {
                // Stop the recorder and get the video file
                String videoFilePath = String.valueOf(recorder.get().stopAndSave(testMethodName));
                File videoFile = new File(videoFilePath);

                // Log the file path for debugging
                LogsManger.info("Video file saved at: " + videoFile.getAbsolutePath());

                // Convert the video to .mp4 format
                File mp4File = encodeRecording(videoFile);
                LogsManger.info("Recording Stopped and Converted to MP4: " + mp4File.getName());
            }
        } catch (Exception e) {
            LogsManger.error("Failed to stop recording: " + e.getMessage());
        } finally {
            recorder.remove();
        }
    }
    private static File encodeRecording(File sourceFile) {
        File targetFile=new File(sourceFile.getParent(),sourceFile.getName().replace(".avi",".mp4"));
        try {

            AudioAttributes audio = new AudioAttributes();
            audio.setCodec("aac"); // AAC audio codec

            VideoAttributes video = new VideoAttributes();
            video.setCodec("libx264"); // H.264 video codec

            EncodingAttributes encodingAttributes = new EncodingAttributes();
            encodingAttributes.setOutputFormat("mp4"); // Output format
            encodingAttributes.setAudioAttributes(audio);
            encodingAttributes.setVideoAttributes(video);
            Encoder encoder=new Encoder();
            encoder.encode(new MultimediaObject(sourceFile),targetFile,encodingAttributes);
            if(targetFile.exists()) {
                sourceFile.delete();
                LogsManger.info("Original file deleted: " + sourceFile.getName());
            }

        } catch (Exception e) {
            LogsManger.error("Error during video encoding: " + e.getMessage());
        }
        return sourceFile; // Return original if an error occurs

    }



    public static void startRecording() {
        if (PropertyReader.getProperty("recordTests").equalsIgnoreCase("true")) {
            try {
                // Ensure the recordings directory exists
                File recordingsDir = new File(RECORDING_PATH);
                if (!recordingsDir.exists()) {
                    recordingsDir.mkdirs();
                }
                //TODO: Check if the execution type is local
                // Configure the recorder to use the custom directory and file name
                if(PropertyReader.getProperty("excutionType").equalsIgnoreCase("local")){
                    recorder.set(RecorderFactory.getRecorder(VideoRecorder.conf().recorderType()));
                    // Start recording
                    recorder.get().start();
                    LogsManger.info("Recording Started");

                }

            } catch (Exception e) {
                LogsManger.error("Failed to start recording: " + e.getMessage());
            }
        }
    }
}
