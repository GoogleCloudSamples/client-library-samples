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

# [START bigtable_v2_bigtabletableadmin_authorizedview_get]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableTableAdminClient()


def get_authorized_view(
    project_id: str, instance_id: str, table_id: str, authorized_view_id: str
) -> None:
    """Retrieves an authorized view from a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID where the Bigtable instance is
          located.
        instance_id: The ID of the existing Bigtable instance (for example,
          'example-instance').
        table_id: The ID of the existing Bigtable table (for example,
          'example-table').
        authorized_view_id: The ID of the existing authorized view to retrieve
          (for example, 'example-view').
    """
    name = (
        f"projects/{project_id}/instances/{instance_id}/tables/{table_id}/"
        f"authorizedViews/{authorized_view_id}"
    )

    request = bigtable_admin_v2.GetAuthorizedViewRequest(
        name=name,
    )

    try:
        response = client.get_authorized_view(request=request)
        print(f"Retrieved authorized view: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get authorized view {authorized_view_id} in "
            f"project={project_id} instance={instance_id} table={table_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_authorizedview_get]