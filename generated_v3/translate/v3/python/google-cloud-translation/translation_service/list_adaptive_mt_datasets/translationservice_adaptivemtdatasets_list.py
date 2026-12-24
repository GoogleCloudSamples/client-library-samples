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

# [START translate_v3_translationservice_adaptivemtdatasets_list]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def list_adaptive_mt_datasets(project_id: str, location_id: str) -> None:
    """Lists Adaptive MT datasets in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = translate_v3.ListAdaptiveMtDatasetsRequest(
        parent=parent,
    )

    try:
        response = client.list_adaptive_mt_datasets(request=request)
        for dataset in response:
            print(f"Name: {dataset.name}")
            print(f"Display name: {dataset.display_name}")
            print(f"Source language code: {dataset.source_language_code}")
            print(f"Target language code: {dataset.target_language_code}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the location ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAdaptiveMtDatasets request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3_translationservice_adaptivemtdatasets_list]