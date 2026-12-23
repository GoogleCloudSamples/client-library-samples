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

# [START alloydb_v1_alloydbadmin_clusters_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def list_clusters(project_id: str, location_id: str) -> None:
    """Lists AlloyDB clusters in a specified location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region to list clusters from (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = alloydb_v1.ListClustersRequest(parent=parent)

    try:
        page_result = client.list_clusters(request=request)
        for cluster in page_result:
            print(f"Cluster name: {cluster.name}")
            print(f"Display name: {cluster.display_name}")
            print(f"Cluster state: {cluster.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list AlloyDB clusters for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_clusters_list]