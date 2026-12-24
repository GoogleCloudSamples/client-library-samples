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

# [START alloydb_v1_alloydbadmin_instance_update]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1
from google.protobuf import field_mask_pb2

client = alloydb_v1.AlloyDBAdminClient()


def update_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Updates an existing AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster and
          instance reside (for example, 'us-central1').
        cluster_id: The ID of the parent AlloyDB cluster. Sourced from an
          existing cluster.
        instance_id: The ID of the AlloyDB instance to update. Sourced from an
          existing instance.
    """
    instance_name = client.instance_path(
        project_id, location_id, cluster_id, instance_id
    )
    instance = alloydb_v1.Instance(
        name=instance_name,
        display_name="Updated Instance Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_instance(
            instance=instance,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Instance updated successfully: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update instance {instance_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {error.message}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1_alloydbadmin_instance_update]