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

# [START alloydb_v1beta_alloydbadmin_cluster_update]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta
from google.protobuf import field_mask_pb2

client = alloydb_v1beta.AlloyDBAdminClient()


def update_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates an AlloyDB cluster display name.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located.
        cluster_id: The ID of the AlloyDB cluster to update.
    """
    cluster_path = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    )

    cluster = alloydb_v1beta.Cluster(
        name=cluster_path,
        display_name="Updated Cluster Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        # UpdateCluster is a long-running operation; wait for it to complete.
        operation = client.update_cluster(
            cluster=cluster,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Cluster updated: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_cluster failed for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_cluster_update]