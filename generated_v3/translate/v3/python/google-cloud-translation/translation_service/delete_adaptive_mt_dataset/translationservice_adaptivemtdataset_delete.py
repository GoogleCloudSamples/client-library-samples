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

# [START translate_v3_translationservice_adaptivemtdataset_delete]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def delete_adaptive_mt_dataset(
    project_id: str, location_id: str, adaptive_mt_dataset_id: str
) -> None:
    """Deletes an Adaptive MT dataset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the dataset (for example, 'us-central1').
        adaptive_mt_dataset_id: The ID of the Adaptive MT dataset to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/adaptiveMtDatasets/{adaptive_mt_dataset_id}"
    )

    try:
        client.delete_adaptive_mt_dataset(name=name)
        print(f"Deleted Adaptive MT dataset: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteAdaptiveMtDataset request failed for dataset {adaptive_mt_dataset_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3_translationservice_adaptivemtdataset_delete]