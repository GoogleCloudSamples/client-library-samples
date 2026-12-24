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

# [START networkconnectivity_v1beta_datatransferservice_destination_update]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta
from google.protobuf import field_mask_pb2

client = networkconnectivity_v1beta.DataTransferServiceClient()


def update_destination(
    project_id: str,
    location_id: str,
    multicloud_data_transfer_config_id: str,
    destination_id: str,
) -> None:
    """Updates a Destination resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) ID.
        multicloud_data_transfer_config_id: The ID of the parent MulticloudDataTransferConfig resource.
        destination_id: The ID of the Destination resource to update.
    """
    destination_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"multicloudDataTransferConfigs/{multicloud_data_transfer_config_id}/"
        f"destinations/{destination_id}"
    )
    destination = networkconnectivity_v1beta.Destination(
        name=destination_name,
        description="Updated destination description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_destination(
            destination=destination,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated destination: {response.name}")
        print(f"Destination description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_destination failed for project_id={project_id}, "
            f"location_id={location_id}, "
            f"multicloud_data_transfer_config_id={multicloud_data_transfer_config_id}, "
            f"destination_id={destination_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END networkconnectivity_v1beta_datatransferservice_destination_update]