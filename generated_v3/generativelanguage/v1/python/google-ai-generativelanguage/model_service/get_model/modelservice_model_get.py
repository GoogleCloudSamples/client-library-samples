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

# [START generativelanguage_v1_modelservice_model_get]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1

client = generativelanguage_v1.ModelServiceClient()


def get_model(model_id: str) -> None:
    """Use the get_model method

    Args:
        model_id: The identifier of the Model. Server-defined; retrieve from an existing model or by listing models.
    """
    name = f"models/{model_id}"

    try:
        response = client.get_model(name=name)
        print(f"Model Name: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetModel request failed for model {model_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1_modelservice_model_get]