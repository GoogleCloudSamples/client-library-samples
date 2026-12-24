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

# [START alloydb_v1_alloydbadmin_instance_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def get_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Retrieve details of an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID containing the AlloyDB cluster and instance.
        location_id: The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
        cluster_id: The identifier of the AlloyDB cluster.
        instance_id: The identifier of the AlloyDB instance.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"

    request = alloydb_v1.GetInstanceRequest(name=name)

    try:
        response = client.get_instance(request=request)
        print(f"Retrieved instance: {response.name}")
        print(f"Instance state: {response.state.name}")
        print(f"Instance type: {response.instance_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve AlloyDB instance {instance_id} in cluster {cluster_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_instance_get]