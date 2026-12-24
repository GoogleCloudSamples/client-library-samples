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

# [START generativelanguage_v1alpha_modelservice_models_list]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1alpha

client = generativelanguage_v1alpha.ModelServiceClient()


def list_models() -> None:
    """List available models using the ModelService.

    Args:

    """
    request = generativelanguage_v1alpha.ListModelsRequest(
        page_size=10,
    )

    try:
        response = client.list_models(request=request)
        for model in response:
            print(f"Model: {model.name}")
            print(f"Display Name: {model.display_name}")
            print(f"Description: {model.description}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Check that credentials have permissions for the requested resource: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListModels operation failed: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1alpha_modelservice_models_list]