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

# [START bigqueryreservation_v1_reservationservice_assignments_search]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_reservation_v1

client = bigquery_reservation_v1.ReservationServiceClient()


def search_assignments(project_id: str, location_id: str) -> None:
    """Use the search_assignments method to search reservation assignments.

    Args:
        project_id: The Google Cloud project ID of the admin project.
        location_id: The geographic location of the reservations (for example, 'US' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    query = f"assignee=projects/{project_id}"

    request = bigquery_reservation_v1.SearchAssignmentsRequest(
        parent=parent,
        query=query,
    )

    try:
        page_result = client.search_assignments(request=request)
        for assignment in page_result:
            print(f"Assignment name: {assignment.name}")
            print(f"Assignee: {assignment.assignee}")
            print(f"Job type: {assignment.job_type.name}")
            print(f"State: {assignment.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Check that credentials have permissions to search assignments in the project: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SearchAssignments failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END bigqueryreservation_v1_reservationservice_assignments_search]