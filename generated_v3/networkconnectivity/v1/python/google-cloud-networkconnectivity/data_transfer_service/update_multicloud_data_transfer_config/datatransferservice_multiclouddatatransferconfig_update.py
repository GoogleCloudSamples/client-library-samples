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

# [START networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1
from google.protobuf import field_mask_pb2

client = networkconnectivity_v1.DataTransferServiceClient()


def update_multicloud_data_transfer_config(
    project_id: str, location_id: str, multicloud_data_transfer_config_id: str
) -> None:
    """Use the update_multicloud_data_transfer_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        multicloud_data_transfer_config_id: The identifier of the MulticloudDataTransferConfig to update. Sourced from an existing MulticloudDataTransferConfig resource.
    """
    multicloud_data_transfer_config = (
        networkconnectivity_v1.MulticloudDataTransferConfig(
            name=(
                f"projects/{project_id}/locations/{location_id}/"
                f"multicloudDataTransferConfigs/{multicloud_data_transfer_config_id}"
            ),
            description="Updated sample multicloud data transfer config",
        )
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_multicloud_data_transfer_config(
            multicloud_data_transfer_config=multicloud_data_transfer_config,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated multicloud data transfer config: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: UpdateMulticloudDataTransferConfig request failed for "
            f"multicloud data transfer config {multicloud_data_transfer_config_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_update]