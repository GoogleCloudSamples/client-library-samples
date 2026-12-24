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

# [START generativelanguage_v1beta3_modelservice_models_list]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta3


def list_models() -> None:
    """Lists available models."""
    client = generativelanguage_v1beta3.ModelServiceClient()
    request = generativelanguage_v1beta3.ListModelsRequest(page_size=10)

    try:
        pager = client.list_models(request=request)
        found_models = False
        for model in pager:
            print(f"Model: {model.name}")
            print(f"Display Name: {model.display_name}")
            print(f"Description: {model.description}")
            found_models = True
        if not found_models:
            print("No models found.")
    except google.api_core.exceptions.GoogleAPIError as e:
        print(f"Error: ListModels request failed: {e}", file=sys.stderr)


if __name__ == "__main__":
    list_models()
# [END generativelanguage_v1beta3_modelservice_models_list]