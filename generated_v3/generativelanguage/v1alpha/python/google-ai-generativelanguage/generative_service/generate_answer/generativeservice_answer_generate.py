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

# [START generativelanguage_v1alpha_generativeservice_generate_answer]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha

client = generativelanguage_v1alpha.GenerativeServiceClient()


def generate_answer(model_id: str) -> None:
    """Generates an answer grounded in the provided passages.

    Args:
        model_id: The ID of the model to use for generating the grounded response (for example, 'aqa').
    """
    model = f"models/{model_id}"
    answer_style = (
        generativelanguage_v1alpha.GenerateAnswerRequest.AnswerStyle.ABSTRACTIVE
    )
    contents = [
        generativelanguage_v1alpha.Content(
            parts=[
                generativelanguage_v1alpha.Part(
                    text="What is the speed of light in a vacuum?"
                )
            ]
        )
    ]
    inline_passages = generativelanguage_v1alpha.GroundingPassages(
        passages=[
            generativelanguage_v1alpha.GroundingPassage(
                id="passage1",
                content=generativelanguage_v1alpha.Content(
                    parts=[
                        generativelanguage_v1alpha.Part(
                            text="The speed of light in vacuum is approximately 299,792,458 meters per second."
                        )
                    ]
                ),
            )
        ]
    )

    request = generativelanguage_v1alpha.GenerateAnswerRequest(
        model=model,
        contents=contents,
        inline_passages=inline_passages,
        answer_style=answer_style,
    )

    try:
        response = client.generate_answer(request=request)
        print(f"Answer: {response.answer.content.parts[0].text}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check that the model ID and passage formatting are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GenerateAnswer failed for model {model_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1alpha_generativeservice_generate_answer]