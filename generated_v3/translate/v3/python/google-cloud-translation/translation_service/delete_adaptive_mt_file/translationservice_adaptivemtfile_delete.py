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

# [START translate_v3_translationservice_adaptivemtfile_delete]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def delete_adaptive_mt_file(
    project_id: str,
    location_id: str,
    adaptive_mt_dataset_id: str,
    adaptive_mt_file_id: str,
) -> None:
    """Deletes an Adaptive MT file.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        adaptive_mt_dataset_id: The ID of the parent Adaptive MT dataset.
        adaptive_mt_file_id: The ID of the Adaptive MT file to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"adaptiveMtDatasets/{adaptive_mt_dataset_id}/"
        f"adaptiveMtFiles/{adaptive_mt_file_id}"
    )

    try:
        client.delete_adaptive_mt_file(name=name)
        print(f"Deleted Adaptive MT file: {name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: Adaptive MT file not found for project_id={project_id}, "
            f"location={location_id}, dataset_id={adaptive_mt_dataset_id}, "
            f"file_id={adaptive_mt_file_id}: {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to delete Adaptive MT file for project_id={project_id}, "
            f"location={location_id}, dataset_id={adaptive_mt_dataset_id}, "
            f"file_id={adaptive_mt_file_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END translate_v3_translationservice_adaptivemtfile_delete]