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

# [START alloydb_v1beta_alloydbadmin_failover_instance]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def failover_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Forces a failover for a highly available primary AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster resides (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster. Caller-specified upon cluster creation.
        instance_id: The ID of the primary AlloyDB instance to failover. Caller-specified upon instance creation.
    """
    name = client.instance_path(
        project_id, location_id, cluster_id, instance_id
    )

    try:
        # Initiate failover for the primary instance to an active standby.
        operation = client.failover_instance(name=name)
        print(f"Waiting for failover operation: {operation.operation.name}")

        response = operation.result()
        print(f"Failover completed for instance: {response.name}")
        print(f"Instance state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to failover AlloyDB instance {instance_id} in project {project_id}, location {location_id}, cluster {cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_failover_instance]