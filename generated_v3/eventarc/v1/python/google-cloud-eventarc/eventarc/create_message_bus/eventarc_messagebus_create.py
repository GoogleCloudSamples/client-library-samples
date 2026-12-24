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

# [START eventarc_v1_eventarc_messagebus_create]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_v1

client = eventarc_v1.EventarcClient()


def create_message_bus(message_bus_id: str, project_id: str, location_id: str) -> None:
    """Use the create_message_bus method

    Args:
        message_bus_id: The caller-chosen identifier to be assigned to the MessageBus. Must match the format ^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the message bus will be created.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    message_bus = eventarc_v1.MessageBus(
        logging_config=eventarc_v1.LoggingConfig(
            log_severity=eventarc_v1.LoggingConfig.LogSeverity.INFO
        )
    )

    try:
        operation = client.create_message_bus(
            parent=parent,
            message_bus=message_bus,
            message_bus_id=message_bus_id,
        )
        response = operation.result()
        print(f"Created message bus: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the message bus ID is unique within the project and location: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateMessageBus failed for message bus {message_bus_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END eventarc_v1_eventarc_messagebus_create]