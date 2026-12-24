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

# [START servicemanagement_v1_servicemanager_servicerollout_create]
import sys

from google.api_core import exceptions
from google.cloud import servicemanagement_v1


def create_service_rollout(service_config_id: str, service_name: str) -> None:
    """Creates a service rollout for a managed service.

    Args:
        service_config_id: The server-generated ID of an existing service
            configuration for the service to roll out.
        service_name: The name of the service to create a rollout for.
    """
    client = servicemanagement_v1.ServiceManagerClient()

    rollout = servicemanagement_v1.Rollout(
        service_name=service_name,
        traffic_percent_strategy=servicemanagement_v1.Rollout.TrafficPercentStrategy(
            percentages={service_config_id: 100.0}
        ),
    )

    try:
        operation = client.create_service_rollout(
            service_name=service_name,
            rollout=rollout,
        )
        response = operation.result()
        print(f"Created rollout: {response.rollout_id}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the service and service configuration exist: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPIError as e:
        print(
            f"Error: CreateServiceRollout request failed for service {service_name} with configuration {service_config_id}: {e}",
            file=sys.stderr,
        )
# [END servicemanagement_v1_servicemanager_servicerollout_create]