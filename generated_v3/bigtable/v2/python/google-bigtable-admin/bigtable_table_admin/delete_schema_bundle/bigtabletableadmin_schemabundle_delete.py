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

# [START bigtable_v2_bigtabletableadmin_schemabundle_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BigtableTableAdminClient()


def delete_schema_bundle(
    project_id: str, instance_id: str, table_id: str, schema_bundle_id: str
) -> None:
    """Deletes a schema bundle from a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: The ID of the Bigtable instance (for example, 'example-instance-id').
        table_id: The ID of the Bigtable table (for example, 'example-table-id').
        schema_bundle_id: The ID of the schema bundle to delete (for example, 'example-schemabundle-id').
    """
    name = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}/schemaBundles/{schema_bundle_id}"

    try:
        client.delete_schema_bundle(name=name)
        print(f"Deleted schema bundle: {name}")
    except (
        google.api_core.exceptions.GoogleAPICallError,
        google.api_core.exceptions.RetryError,
    ) as e:
        print(
            f"error: delete_schema_bundle failed for project_id={project_id}, "
            f"instance_id={instance_id}, table_id={table_id}, "
            f"schema_bundle_id={schema_bundle_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END bigtable_v2_bigtabletableadmin_schemabundle_delete]