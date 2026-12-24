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

# [START bigtable_v2_bigtableinstanceadmin_materializedview_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableInstanceAdminClient()


def delete_materialized_view(
    project_id: str, instance_id: str, materialized_view_id: str
) -> None:
    """Deletes a Bigtable materialized view.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Bigtable instance containing the materialized view.
        materialized_view_id: The ID of the Bigtable materialized view to delete.
    """
    name = f"projects/{project_id}/instances/{instance_id}/materializedViews/{materialized_view_id}"

    try:
        client.delete_materialized_view(name=name)
        print(f"Deleted materialized view: {materialized_view_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete materialized view {materialized_view_id} in instance {instance_id} (project {project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtableinstanceadmin_materializedview_delete]