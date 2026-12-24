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

# [START alloydb_v1alpha_alloydbadmin_failover_instance]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def failover_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Fails over an AlloyDB instance to its standby.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster and
          instance reside (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster containing the primary instance.
        instance_id: The ID of the primary AlloyDB instance to trigger failover
          on.
    """
    name = client.instance_path(project_id, location_id, cluster_id, instance_id)

    request = alloydb_v1alpha.FailoverInstanceRequest(
        name=name,
    )

    try:
        operation = client.failover_instance(request=request)
        print("Waiting for instance failover operation to complete...")

        response = operation.result()
        print(f"Failover completed successfully for instance: {response.name}")
        print(f"Instance state: {response.state.name}")
    except (
        google.api_core.exceptions.GoogleAPICallError,
        google.api_core.exceptions.RetryError,
    ) as e:
        print(
            f"error: failed to fail over instance {instance_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1alpha_alloydbadmin_failover_instance]