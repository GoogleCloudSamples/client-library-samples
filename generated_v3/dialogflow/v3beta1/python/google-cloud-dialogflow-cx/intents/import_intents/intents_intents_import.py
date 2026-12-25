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

# [START dialogflow_v3beta1_intents_import_intents]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def import_intents(
    project_id: str, location_id: str, agent_id: str, intents_uri: str
) -> None:
    """Imports intents into a Dialogflow CX agent from Cloud Storage.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, 'example-agent-id').
        intents_uri: The Google Cloud Storage URI to import intents from (for example, 'gs://example-bucket/intents.json').
    """
    # Construct the parent agent resource name.
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    # Use a regional API endpoint when the location is not global.
    if location_id != "global":
        intents_client = dialogflowcx_v3beta1.IntentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        intents_client = dialogflowcx_v3beta1.IntentsClient()

    request = dialogflowcx_v3beta1.ImportIntentsRequest(
        parent=parent,
        intents_uri=intents_uri,
    )

    try:
        # ImportIntents initiates a long-running operation.
        operation = intents_client.import_intents(request=request)
        response = operation.result()
        print(f"Imported intents: {list(response.intents)}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: import_intents failed for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_intents_import_intents]