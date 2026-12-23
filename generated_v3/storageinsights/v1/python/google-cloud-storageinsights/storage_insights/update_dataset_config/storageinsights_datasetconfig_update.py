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

# [START storageinsights_v1_storageinsights_datasetconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import storageinsights_v1
from google.protobuf import field_mask_pb2

client = storageinsights_v1.StorageInsightsClient()


def update_dataset_config(project_id: str, location_id: str, dataset_config_id: str) -> None:
    """Updates a Storage Insights dataset configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the dataset configuration (for example, 'us-central1').
        dataset_config_id: The ID of the dataset configuration to update. This is a caller-chosen identifier that must not contain hyphens (for example, 'example_dataset_config').
    """
    dataset_config_name = (
        f"projects/{project_id}/locations/{location_id}/datasetConfigs/{dataset_config_id}"
    )

    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    dataset_config = storageinsights_v1.DatasetConfig(
        name=dataset_config_name,
        description="Updated description for dataset configuration",
    )

    try:
        operation = client.update_dataset_config(
            dataset_config=dataset_config,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated dataset configuration: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update dataset config (project_id={project_id}, location_id={location_id}, dataset_config_id={dataset_config_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END storageinsights_v1_storageinsights_datasetconfig_update]