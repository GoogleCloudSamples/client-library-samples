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

# [START eventarc_v1_eventarc_trigger_delete]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_v1

client = eventarc_v1.EventarcClient()


def delete_trigger(project_id: str, location_id: str, trigger_id: str) -> None:
    """Use the delete_trigger method to delete an Eventarc trigger.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the trigger.
        trigger_id: The identifier of the Eventarc trigger to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/triggers/{trigger_id}"

    try:
        operation = client.delete_trigger(name=name)
        operation.result()
        print(f"Deleted trigger: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the trigger exists and the trigger ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteTrigger request failed for trigger {trigger_id} in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END eventarc_v1_eventarc_trigger_delete]