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

# [START jobs_v4_eventservice_clientevent_create]
from datetime import datetime, timezone
import sys
import uuid

import google.api_core.exceptions
from google.cloud import talent_v4


def create_client_event(project_id: str, tenant_id: str, job_id: str) -> None:
    """Creates a client event for a specified job.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The ID of the tenant.
        job_id: The ID of the target job.
    """
    client = talent_v4.EventServiceClient()

    parent = f"projects/{project_id}/tenants/{tenant_id}"
    client_event = talent_v4.ClientEvent(
        request_id=str(uuid.uuid4()),
        event_id=str(uuid.uuid4()),
        create_time=datetime.now(timezone.utc),
        job_event=talent_v4.JobEvent(
            type_=talent_v4.JobEvent.JobEventType.VIEW,
            jobs=[f"{parent}/jobs/{job_id}"],
        ),
    )

    try:
        response = client.create_client_event(
            parent=parent,
            client_event=client_event,
        )
        print(f"Created client event: {response.event_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: CreateClientEvent request failed for tenant {tenant_id} and job {job_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END jobs_v4_eventservice_clientevent_create]