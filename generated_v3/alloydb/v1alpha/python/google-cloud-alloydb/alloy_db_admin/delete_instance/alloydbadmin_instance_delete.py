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

# [START alloydb_v1alpha_alloydbadmin_instance_delete]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def delete_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Deletes an AlloyDB instance using the delete_instance method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster and
          instance are located.
        cluster_id: The AlloyDB cluster ID.
        instance_id: The ID of the AlloyDB instance to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"clusters/{cluster_id}/instances/{instance_id}"
    )

    try:
        # DeleteInstance initiates a long-running operation
        operation = client.delete_instance(name=name)
        operation.result()
        print(f"Deleted instance: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to delete AlloyDB instance {instance_id} in "
            f"cluster {cluster_id} (project_id={project_id}, "
            f"location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_instance_delete]