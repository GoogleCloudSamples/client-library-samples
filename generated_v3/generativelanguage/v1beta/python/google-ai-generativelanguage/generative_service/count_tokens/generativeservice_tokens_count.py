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

# [START generativelanguage_v1beta_generativeservice_count_tokens]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.GenerativeServiceClient()


def count_tokens(model_id: str) -> None:
    """Use the count_tokens method

    Args:
        model_id: Server-generated or predefined ID of the Model to use, such as one returned by the ListModels method (for example, 'gemini-1.5-flash').
    """
    model = f"models/{model_id}"
    contents = [
        generativelanguage_v1beta.Content(
            role="user",
            parts=[
                generativelanguage_v1beta.Part(
                    text="Explain how tokenization works in large language models."
                )
            ],
        )
    ]

    request = generativelanguage_v1beta.CountTokensRequest(
        model=model,
        contents=contents,
    )

    try:
        response = client.count_tokens(request=request)
        print(f"Total tokens: {response.total_tokens}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CountTokens request failed for model {model_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1beta_generativeservice_count_tokens]