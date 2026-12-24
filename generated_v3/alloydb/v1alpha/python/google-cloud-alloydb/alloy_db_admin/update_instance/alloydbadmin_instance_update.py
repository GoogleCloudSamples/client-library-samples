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

# [START alloydb_v1alpha_alloydbadmin_instance_update]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha
from google.protobuf import field_mask_pb2

client = alloydb_v1alpha.AlloyDBAdminClient()


def update_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Updates an existing AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster and instance reside (for example, 'us-central1').
        cluster_id: The ID of the parent AlloyDB cluster. Must be 1-63 characters, lowercase letters, numbers, and hyphens.
        instance_id: The ID of the AlloyDB instance to update. Must be 1-63 characters, lowercase letters, numbers, and hyphens.
    """
    instance = alloydb_v1alpha.Instance(
        name=f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}",
        display_name="Updated Instance Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = alloydb_v1alpha.UpdateInstanceRequest(
        instance=instance,
        update_mask=update_mask,
    )

    try:
        operation = client.update_instance(request=request)
        response = operation.result()
        print(f"Updated instance: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: failed to update instance {instance_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_instance_update]