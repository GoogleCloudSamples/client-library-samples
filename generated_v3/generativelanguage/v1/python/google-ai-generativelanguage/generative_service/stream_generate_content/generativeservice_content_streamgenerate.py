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

# [START generativelanguage_v1_generativeservice_stream_generate_content]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1


def stream_generate_content(model_id: str) -> None:
    """Streams content generation using GenerativeServiceClient.

    Args:
        model_id: The model identifier to use for content generation.
    """
    client = generativelanguage_v1.GenerativeServiceClient()

    contents = generativelanguage_v1.Content(
        parts=[
            generativelanguage_v1.Part(
                text="Explain quantum computing in one sentence."
            )
        ]
    )
    model = f"models/{model_id}"

    try:
        response_stream = client.stream_generate_content(
            model=model,
            contents=[contents],
        )
        for chunk in response_stream:
            for candidate in chunk.candidates:
                for part in candidate.content.parts:
                    if getattr(part, "thought", False):
                        continue
                    if part.text:
                        print(part.text, end="", flush=True)
        print()
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the model resource exists and the model ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: StreamGenerateContent request failed for model {model_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1_generativeservice_stream_generate_content]