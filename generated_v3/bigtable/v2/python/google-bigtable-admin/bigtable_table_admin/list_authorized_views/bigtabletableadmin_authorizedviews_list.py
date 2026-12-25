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

# [START bigtable_v2_bigtabletableadmin_authorizedviews_list]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableTableAdminClient()


def list_authorized_views(project_id: str, instance_id: str, table_id: str) -> None:
    """List authorized views for a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Bigtable instance containing the table.
        table_id: The ID of the Bigtable table from which to list authorized views.
    """
    parent = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"

    try:
        response = client.list_authorized_views(parent=parent)
        for authorized_view in response:
            print(f"Authorized view name: {authorized_view.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list authorized views for project_id={project_id} "
            f"instance_id={instance_id} table_id={table_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_authorizedviews_list]