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

# [START container_v1beta1_clustermanager_complete_ip_rotation]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def complete_ip_rotation(project_id: str, location_id: str, cluster_id: str) -> None:
    """Completes master IP rotation for a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or zone) where the cluster resides.
        cluster_id: The name of the cluster.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        request = container_v1beta1.CompleteIPRotationRequest(
            name=name,
        )
        response = client.complete_ip_rotation(request=request)
        print(f"Operation name: {response.name}")
        print(f"Operation status: {response.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to complete IP rotation for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_complete_ip_rotation]