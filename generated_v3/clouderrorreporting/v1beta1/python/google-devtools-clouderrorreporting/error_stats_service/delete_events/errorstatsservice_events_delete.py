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

# [START clouderrorreporting_v1beta1_errorstatsservice_events_delete]
import sys

import google.api_core.exceptions
from google.cloud import errorreporting_v1beta1


def delete_events(project_id: str) -> None:
    """Deletes all error events for a project.

    Args:
        project_id: The Google Cloud project ID hosting the error events.
    """
    client = errorreporting_v1beta1.ErrorStatsServiceClient()

    project_name = f"projects/{project_id}"

    request = errorreporting_v1beta1.DeleteEventsRequest(
        project_name=project_name,
    )

    try:
        client.delete_events(request=request)
        print(f"Deleted events for project: {project_name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteEvents request failed for project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END clouderrorreporting_v1beta1_errorstatsservice_events_delete]