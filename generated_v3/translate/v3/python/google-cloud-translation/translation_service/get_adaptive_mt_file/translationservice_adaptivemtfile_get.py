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

# [START translate_v3_translationservice_adaptivemtfile_get]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def get_adaptive_mt_file(
    project_id: str, location_id: str, dataset_id: str, file_id: str
) -> None:
    """Use the get_adaptive_mt_file method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Adaptive MT resources reside (for example, 'us-central1').
        dataset_id: The identifier of the Adaptive MT dataset (for example, 'example-dataset-id').
        file_id: The server-generated identifier of the Adaptive MT file (for example, 'example-file-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"adaptiveMtDatasets/{dataset_id}/adaptiveMtFiles/{file_id}"
    )

    try:
        response = client.get_adaptive_mt_file(name=name)
        print(f"File name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Entry count: {response.entry_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get Adaptive MT file (project_id={project_id}, location_id={location_id}, dataset_id={dataset_id}, file_id={file_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END translate_v3_translationservice_adaptivemtfile_get]