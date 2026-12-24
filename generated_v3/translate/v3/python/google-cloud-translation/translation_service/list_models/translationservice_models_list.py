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

# [START translate_v3_translationservice_models_list]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3


def list_models(project_id: str, location_id: str) -> None:
    """Lists translation models in a given location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the translation models are hosted (for example, 'us-central1').
    """
    client = translate_v3.TranslationServiceClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_models(parent=parent)
        model_count = 0
        for model in response:
            model_count += 1
            print(f"Model: {model.name}")
            print(f"Display name: {model.display_name}")

        if model_count == 0:
            print(f"No models found in location {location_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListModels request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3_translationservice_models_list]