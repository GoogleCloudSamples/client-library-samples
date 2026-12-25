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

# [START generativelanguage_v1beta_generativeservice_generate_answer]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.GenerativeServiceClient()


def generate_answer(model_id: str) -> None:
    """Generates an answer grounded in the provided passages.

    Args:
        model_id: The identifier of the Model to use for generating grounded answers.
    """
    contents = generativelanguage_v1beta.Content(
        role="user",
        parts=[
            generativelanguage_v1beta.Part(
                text="What causes the sky to appear blue?"
            )
        ],
    )
    model = f"models/{model_id}"
    answer_style = (
        generativelanguage_v1beta.GenerateAnswerRequest.AnswerStyle.ABSTRACTIVE
    )
    inline_passages = generativelanguage_v1beta.GroundingPassages(
        passages=[
            generativelanguage_v1beta.GroundingPassage(
                id="passage1",
                content=generativelanguage_v1beta.Content(
                    parts=[
                        generativelanguage_v1beta.Part(
                            text=(
                                "Rayleigh scattering causes the sky to appear"
                                " blue because shorter wavelengths of light are"
                                " scattered more by the atmosphere."
                            )
                        )
                    ]
                ),
            )
        ]
    )

    request = generativelanguage_v1beta.GenerateAnswerRequest(
        model=model,
        contents=[contents],
        answer_style=answer_style,
        inline_passages=inline_passages,
    )

    try:
        response = client.generate_answer(request=request)
        if response.answer and response.answer.content.parts:
            print(f"Generated answer: {response.answer.content.parts[0].text}")
        else:
            print("No answer was generated.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: GenerateAnswer request failed for model {model}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1beta_generativeservice_generate_answer]