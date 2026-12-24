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

# [START alloydb_v1_alloydbadmin_failover_instance]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def failover_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Use the failover_instance method to trigger a high-availability failover.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster.
        instance_id: The ID of the primary AlloyDB instance to fail over.
    """
    name = client.instance_path(project_id, location_id, cluster_id, instance_id)

    request = alloydb_v1.FailoverInstanceRequest(name=name)

    try:
        # Initiates failover and waits for the long-running operation to complete.
        operation = client.failover_instance(request=request)
        response = operation.result()
        print(f"Failover operation completed for instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to fail over instance {instance_id} in cluster {cluster_id}, "
            f"location {location_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_failover_instance]