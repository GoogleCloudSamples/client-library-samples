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

# [START bigtable_v2_bigtableinstanceadmin_logicalview_get]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableInstanceAdminClient()


def get_logical_view(project_id: str, instance_id: str, logical_view_id: str) -> None:
    """Retrieves a logical view from a Cloud Bigtable instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Cloud Bigtable instance containing the logical view (for example, 'example-instance').
        logical_view_id: The ID of the logical view to retrieve (for example, 'example-logical-view').
    """
    name = f"projects/{project_id}/instances/{instance_id}/logicalViews/{logical_view_id}"

    try:
        response = client.get_logical_view(name=name)
        print(f"Retrieved logical view: {response.name}")
        print(f"Deletion protection: {response.deletion_protection}")
        print(f"Etag: {response.etag}")
        print(f"Query: {response.query}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get logical view {logical_view_id} in instance {instance_id} (project={project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtableinstanceadmin_logicalview_get]