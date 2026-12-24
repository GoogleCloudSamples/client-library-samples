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

# [START alloydb_v1beta_alloydbadmin_restart_instance]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def restart_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Restarts an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster and instance reside (for example, 'us-central1').
        cluster_id: The caller-chosen ID of the parent AlloyDB cluster.
        instance_id: The caller-chosen ID of the AlloyDB instance to restart. The instance must already exist.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"

    request = alloydb_v1beta.RestartInstanceRequest(
        name=name,
    )

    try:
        # Long-running operation; wait for restart completion.
        operation = client.restart_instance(request=request)
        response = operation.result()
        print(f"Instance restarted: {response.name}")
        print(f"Current state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to restart instance '{instance_id}' in cluster '{cluster_id}' "
            f"(project_id='{project_id}', location_id='{location_id}'): {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_restart_instance]