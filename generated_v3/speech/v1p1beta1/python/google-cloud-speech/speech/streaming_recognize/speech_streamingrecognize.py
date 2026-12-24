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

# [START speech_v1p1beta1_speech_streaming_recognize]
import sys

import google.api_core.exceptions
from google.cloud import speech_v1p1beta1


def streaming_recognize(language_code: str, audio_content: bytes) -> None:
    """Performs streaming speech recognition on raw audio data.

    Args:
        language_code: The BCP-47 language tag of the supplied audio, for example
            'en-US'.
        audio_content: The raw audio bytes to transcribe.
    """
    client = speech_v1p1beta1.SpeechClient()

    streaming_config = speech_v1p1beta1.StreamingRecognitionConfig(
        config=speech_v1p1beta1.RecognitionConfig(
            encoding=speech_v1p1beta1.RecognitionConfig.AudioEncoding.LINEAR16,
            sample_rate_hertz=16000,
            language_code=language_code,
        ),
        interim_results=True,
    )

    content_bytes = (
        audio_content
        if isinstance(audio_content, bytes)
        else audio_content.encode("utf-8")
    )

    def request_generator():
        chunk_size = 4096
        for i in range(0, len(content_bytes), chunk_size):
            chunk = content_bytes[i : i + chunk_size]
            yield speech_v1p1beta1.StreamingRecognizeRequest(audio_content=chunk)

    try:
        responses = client.streaming_recognize(
            config=streaming_config,
            requests=request_generator(),
        )
        for response in responses:
            for result in response.results:
                if not result.alternatives:
                    continue
                alternative = result.alternatives[0]
                print(f"Transcript: {alternative.transcript}")
                print(f"Confidence: {alternative.confidence}")
                print(f"Is final: {result.is_final}")
        print("Streaming recognition completed.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: streaming_recognize failed (language_code={language_code}): {e}",
            file=sys.stderr,
        )
        raise
# [END speech_v1p1beta1_speech_streaming_recognize]