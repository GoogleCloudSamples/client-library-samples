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

# [START sqladmin_v1beta4_sqlinstancesservice_import]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def import_(project_id: str, instance_id: str) -> None:
    """Imports data from a Cloud Storage SQL dump file into a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID of the project hosting the instance.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    gcp_proj = project_id

    import_context = sqladmin_v1beta4.ImportContext(
        file_type=sqladmin_v1beta4.SqlFileType.SQL,
        uri=f"gs://{gcp_proj}-sql-import/example-database.sql",
        database="example-database",
    )
    body = sqladmin_v1beta4.InstancesImportRequest(
        import_context=import_context,
    )
    request = sqladmin_v1beta4.SqlInstancesImportRequest(
        project=gcp_proj,
        instance=instance_id,
        body=body,
    )

    try:
        operation = client.import_(request=request)
        print(f"Operation Name: {operation.name}")
        print(f"Operation Type: {operation.operation_type.name}")
        print(f"Status: {operation.status.name}")
        print(f"Target ID: {operation.target_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to import data into Cloud SQL instance {instance_id} in project {gcp_proj}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_import]