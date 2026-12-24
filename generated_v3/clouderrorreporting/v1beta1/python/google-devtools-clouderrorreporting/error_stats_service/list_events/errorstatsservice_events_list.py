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

# [START clouderrorreporting_v1beta1_errorstatsservice_events_list]
import sys

import google.api_core.exceptions
from google.cloud import errorreporting_v1beta1

client = errorreporting_v1beta1.ErrorStatsServiceClient()


def list_events(project_id: str, group_id: str) -> None:
    """Lists error events for a specified error group.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        group_id: The server-generated ID of the error group (for example, 'CNjh-auV9_32twE').
    """
    project_name = f"projects/{project_id}"

    request = errorreporting_v1beta1.ListEventsRequest(
        project_name=project_name,
        group_id=group_id,
    )

    try:
        page_result = client.list_events(request=request)
        for event in page_result:
            print(f"Event timestamp: {event.event_time}")
            print(f"Message: {event.message}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list events for project_id={project_id} group_id={group_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END clouderrorreporting_v1beta1_errorstatsservice_events_list]