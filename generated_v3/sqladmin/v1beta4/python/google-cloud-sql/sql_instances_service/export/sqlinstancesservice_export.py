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

# [START sqladmin_v1beta4_sqlinstancesservice_export]
import sys
import time

from google.api_core import exceptions
from google.cloud import sqladmin_v1beta4


def export(project: str, instance_id: str) -> None:
    """Exports data from a Cloud SQL instance to a Cloud Storage bucket.

    Args:
        project: The Google Cloud project ID containing the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID to export data from.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    bucket_name = f"{project}-{instance_id}"[:63].rstrip("-")
    export_uri = f"gs://{bucket_name}/{instance_id}.sql.gz"

    body = sqladmin_v1beta4.InstancesExportRequest(
        export_context=sqladmin_v1beta4.ExportContext(
            uri=export_uri,
            file_type=sqladmin_v1beta4.SqlFileType.SQL,
        )
    )

    request = sqladmin_v1beta4.SqlInstancesExportRequest(
        project=project,
        instance=instance_id,
        body=body,
    )

    try:
        operation = client.export(request=request)

        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(5)
            operation = operations_client.get(
                request=sqladmin_v1beta4.SqlOperationsGetRequest(
                    project=project,
                    operation=operation.name,
                )
            )

        if operation.error and operation.error.errors:
            print(
                f"error: export operation '{operation.name}' failed for "
                f"project='{project}' instance='{instance_id}': {operation.error}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Cloud SQL export operation failed: {operation.error}")

        print(f"Creation Date: {operation.insert_time}")
        print(f"Destination URI: {export_uri}")
        print(f"Instance ID: {operation.target_id}")
        print(f"Operation ID: {operation.name}")
        print(f"Status: {operation.status.name}")
    except exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to export Cloud SQL instance '{instance_id}' "
            f"in project '{project}': {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_export]