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

# [START alloydb_v1alpha_alloydbadmin_instance_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def get_instance(project_id: str, location_id: str, cluster_id: str, instance_id: str) -> None:
    """Retrieves details of an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB instance is located.
        cluster_id: The caller-chosen ID of the existing AlloyDB cluster.
        instance_id: The caller-chosen ID of the existing AlloyDB instance to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"

    try:
        request = alloydb_v1alpha.GetInstanceRequest(name=name)
        response = client.get_instance(request=request)
        print(f"Instance name: {response.name}")
        print(f"Instance state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get AlloyDB instance {instance_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_instance_get]