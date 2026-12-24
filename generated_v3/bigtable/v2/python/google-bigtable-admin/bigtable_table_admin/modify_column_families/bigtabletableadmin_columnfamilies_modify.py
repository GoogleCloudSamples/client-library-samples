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

# [START bigtable_v2_bigtabletableadmin_modify_column_families]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BaseBigtableTableAdminClient()


def modify_column_families(project_id: str, instance_id: str, table_id: str) -> None:
    """Modifies column families of a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The unique ID of the Cloud Bigtable instance.
        table_id: The unique ID of the Cloud Bigtable table.
    """
    name = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"

    gc_rule = bigtable_admin_v2.GcRule(max_num_versions=1)
    column_family = bigtable_admin_v2.ColumnFamily(gc_rule=gc_rule)
    modification = bigtable_admin_v2.ModifyColumnFamiliesRequest.Modification(
        id="cf1",
        create=column_family,
    )
    modifications = [modification]

    try:
        response = client.modify_column_families(
            name=name,
            modifications=modifications,
        )
        print(f"Modified column families for table: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to modify column families for project_id={project_id}, "
            f"instance_id={instance_id}, table_id={table_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_modify_column_families]