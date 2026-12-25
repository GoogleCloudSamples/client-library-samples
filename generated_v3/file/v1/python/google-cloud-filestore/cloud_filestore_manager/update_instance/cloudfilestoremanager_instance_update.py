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

# [START file_v1_cloudfilestoremanager_instance_update]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1
from google.protobuf import field_mask_pb2

client = filestore_v1.CloudFilestoreManagerClient()


def update_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Updates an existing Filestore instance description.

    Args:
        project_id: The Google Cloud project ID containing the Filestore instance.
        location_id: The Google Cloud location (zone) of the Filestore instance.
        instance_id: The identifier of the Filestore instance to update.
    """
    instance = filestore_v1.Instance(
        name=f"projects/{project_id}/locations/{location_id}/instances/{instance_id}",
        description="Updated Filestore instance description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_instance(
            instance=instance,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated Filestore instance: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateInstance request failed for instance {instance_id} "
            f"in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END file_v1_cloudfilestoremanager_instance_update]