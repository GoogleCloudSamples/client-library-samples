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

# [START translate_v3_translationservice_dataset_delete]
import sys

from google.api_core.exceptions import GoogleAPICallError
from google.cloud import translate_v3


def delete_dataset(project_id: str, location_id: str, dataset_id: str) -> None:
    """Deletes a translation dataset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the dataset is located.
        dataset_id: The ID of the dataset to delete.
    """
    client = translate_v3.TranslationServiceClient()
    name = client.dataset_path(project_id, location_id, dataset_id)

    try:
        operation = client.delete_dataset(name=name)
        operation.result()
    except GoogleAPICallError as err:
        lro = getattr(locals().get("operation"), "operation", None)
        if not (lro and lro.done and not lro.HasField("error") and not lro.HasField("response")):
            print(
                f"error: failed to delete dataset {dataset_id} in {project_id}/{location_id}: {err}",
                file=sys.stderr,
            )
            raise
    print(f"Deleted dataset: {name}")
# [END translate_v3_translationservice_dataset_delete]