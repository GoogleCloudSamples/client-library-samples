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

# [START speech_v2_speech_streaming_recognize]
import sys
from typing import Iterator

import google.api_core.exceptions
from google.cloud import speech_v2


def streaming_recognize(project_id: str, location_id: str, recognizer_id: str) -> None:
    """Performs bidirectional streaming speech recognition.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Recognizer, such as 'global' or 'us-central1'.
        recognizer_id: The caller-chosen ID of the Recognizer, or '_' for the implicit default Recognizer.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-speech.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = speech_v2.SpeechClient(client_options=client_options)

    recognizer = f"projects/{project_id}/locations/{location_id}/recognizers/{recognizer_id}"

    decoding_config = speech_v2.ExplicitDecodingConfig(
        encoding=speech_v2.ExplicitDecodingConfig.AudioEncoding.LINEAR16,
        sample_rate_hertz=16000,
        audio_channel_count=1,
    )
    recognition_config = speech_v2.RecognitionConfig(
        explicit_decoding_config=decoding_config,
    )
    streaming_features = speech_v2.StreamingRecognitionFeatures(
        interim_results=True,
    )
    streaming_config = speech_v2.StreamingRecognitionConfig(
        config=recognition_config,
        streaming_features=streaming_features,
    )

    def request_stream() -> Iterator[speech_v2.StreamingRecognizeRequest]:
        # Initial request provides the stream configuration and target Recognizer
        yield speech_v2.StreamingRecognizeRequest(
            recognizer=recognizer,
            streaming_config=streaming_config,
        )
        # Subsequent requests deliver chunks of audio data
        yield speech_v2.StreamingRecognizeRequest(
            audio=b"\x00" * 3200,
        )

    try:
        responses = client.streaming_recognize(requests=request_stream())
        for response in responses:
            for result in response.results:
                if result.alternatives:
                    print(f"Transcript: {result.alternatives[0].transcript}")
        print("Streaming recognition completed successfully.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: StreamingRecognize request failed for Recognizer {recognizer_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END speech_v2_speech_streaming_recognize]