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

# [START bigtable_v2_bigtabletableadmin_undelete_table]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableTableAdminClient()


def undelete_table(project_id: str, instance_id: str, table_id: str) -> None:
    """Restores a deleted Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: The caller-chosen ID of the Bigtable instance containing the deleted table (for example, 'example-instance-id').
        table_id: The caller-chosen ID of the deleted Bigtable table to be restored (for example, 'example-table-id').
    """
    name = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"

    try:
        operation = client.undelete_table(name=name)
        response = operation.result()
        print(f"Undeleted table: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to undelete table project_id={project_id} instance_id={instance_id} table_id={table_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_undelete_table]