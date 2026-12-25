# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START speech_v1_speech_streaming_recognize]
import sys
from typing import Iterator

import google.api_core.exceptions
from google.cloud import speech_v1


def streaming_recognize() -> None:
    """Streams audio data and transcribes speech in real time."""
    client = speech_v1.SpeechClient()

    recognition_config = speech_v1.RecognitionConfig(
        encoding=speech_v1.RecognitionConfig.AudioEncoding.LINEAR16,
        sample_rate_hertz=16000,
        language_code="en-US",
    )
    streaming_config = speech_v1.StreamingRecognitionConfig(
        config=recognition_config,
        interim_results=True,
    )
    # Stream simulated linear PCM 16-bit 16kHz audio content
    audio_content = b"\x00" * 3200

    def request_generator() -> Iterator[speech_v1.StreamingRecognizeRequest]:
        # Subsequent requests deliver chunks of raw audio bytes
        yield speech_v1.StreamingRecognizeRequest(audio_content=audio_content)

    try:
        responses = client.streaming_recognize(
            config=streaming_config,
            requests=request_generator(),
        )
        for response in responses:
            for result in response.results:
                transcript = (
                    result.alternatives[0].transcript if result.alternatives else ""
                )
                print(f"Transcript: {transcript}")
                print(f"Is final: {result.is_final}")
        print("Streaming recognition completed successfully.")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check that the audio configuration matches the audio format: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: StreamingRecognize request failed: {e}", file=sys.stderr)
# [END speech_v1_speech_streaming_recognize]