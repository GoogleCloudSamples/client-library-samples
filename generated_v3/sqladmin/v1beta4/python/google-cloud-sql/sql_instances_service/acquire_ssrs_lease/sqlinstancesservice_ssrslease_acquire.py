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

# [START sqladmin_v1beta4_sqlinstancesservice_acquire_ssrs_lease]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4
from google.protobuf import duration_pb2


def acquire_ssrs_lease(project_id: str, instance_id: str) -> None:
    """Acquires an SSRS lease for a Cloud SQL for SQL Server instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesAcquireSsrsLeaseRequest(
        acquire_ssrs_lease_context=sqladmin_v1beta4.AcquireSsrsLeaseContext(
            setup_login="ssrs_setup",
            service_login="ssrs_service",
            report_database="ReportServer",
            duration=duration_pb2.Duration(seconds=3600),
        )
    )

    request = sqladmin_v1beta4.SqlInstancesAcquireSsrsLeaseRequest(
        project=str(project_id),
        instance=instance_id,
        body=body,
    )

    try:
        response = client.acquire_ssrs_lease(request=request)
        print(f"Operation ID: {response.operation_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to acquire SSRS lease for project={project_id} instance={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_acquire_ssrs_lease]