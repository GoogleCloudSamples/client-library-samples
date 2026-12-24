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

# [START generativelanguage_v1alpha_modelservice_model_get]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha

client = generativelanguage_v1alpha.ModelServiceClient()


def get_model(model_id: str) -> None:
    """Use the get_model method

    Args:
        model_id: The identifier of the Generative Language Model, typically retrieved from ListModels.
    """
    name = f"models/{model_id}"

    request = generativelanguage_v1alpha.GetModelRequest(name=name)

    try:
        response = client.get_model(request=request)
        print(f"Retrieved model: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: GetModel request failed for model {model_id}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1alpha_modelservice_model_get]