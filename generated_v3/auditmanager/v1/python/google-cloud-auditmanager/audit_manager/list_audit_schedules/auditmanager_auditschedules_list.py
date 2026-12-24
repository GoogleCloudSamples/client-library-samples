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

# [START auditmanager_v1_auditmanager_auditschedules_list]
import sys

import google.api_core.exceptions
from google.cloud import auditmanager_v1

client = auditmanager_v1.AuditManagerClient()


def list_audit_schedules(project_id: str, location_id: str) -> None:
    """Lists audit schedules in a specified location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = auditmanager_v1.ListAuditSchedulesRequest(parent=parent)

    try:
        page_result = client.list_audit_schedules(request=request)
        count = 0
        for audit_schedule in page_result:
            print(f"Audit schedule: {audit_schedule.name}")
            count += 1
        if count == 0:
            print(f"No audit schedules found in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list audit schedules for project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END auditmanager_v1_auditmanager_auditschedules_list]