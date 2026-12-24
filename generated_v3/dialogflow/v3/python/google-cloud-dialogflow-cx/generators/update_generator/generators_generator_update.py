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

# [START dialogflow_v3_generators_generator_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.GeneratorsClient()


def update_generator(
    project_id: str, location_id: str, agent_id: str, generator_id: str
) -> None:
    """Updates an existing Dialogflow CX generator.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The region/location ID of the Dialogflow CX agent (for
          example, 'global', 'us-central1').
        agent_id: The ID of the Dialogflow CX agent.
        generator_id: The ID of the Dialogflow CX generator to update.
    """
    # Configure the client endpoint if the target agent resides in a regional location
    generator_client = client
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
        generator_client = dialogflowcx_v3.GeneratorsClient(
            client_options=client_options
        )

    generator_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"generators/{generator_id}"
    )

    generator = dialogflowcx_v3.Generator(
        name=generator_name,
        display_name="Updated Generator Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = generator_client.update_generator(
            generator=generator,
            update_mask=update_mask,
        )
        print(f"Updated generator name: {response.name}")
        print(f"Updated display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_generator failed for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id} "
            f"generator_id={generator_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3_generators_generator_update]