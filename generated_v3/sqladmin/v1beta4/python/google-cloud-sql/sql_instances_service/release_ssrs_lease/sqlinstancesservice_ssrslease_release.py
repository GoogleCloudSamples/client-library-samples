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

# [START sqladmin_v1beta4_sqlinstancesservice_release_ssrs_lease]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def release_ssrs_lease(project_id: str, instance_id: str) -> None:
    """Releases an SSRS lease on a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesReleaseSsrsLeaseRequest(
        project=str(project_id),
        instance=instance_id,
    )

    try:
        response = client.release_ssrs_lease(request=request)
        print(f"SSRS lease released. Operation ID: {response.operation_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to release SSRS lease for project_id={project_id} "
            f"instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_release_ssrs_lease]