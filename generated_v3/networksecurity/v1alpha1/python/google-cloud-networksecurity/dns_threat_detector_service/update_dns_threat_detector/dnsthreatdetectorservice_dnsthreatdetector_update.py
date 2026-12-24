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

# [START networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2


def update_dns_threat_detector(
    project_id: str, location_id: str, dns_threat_detector_id: str
) -> None:
    """Updates an existing DNS threat detector.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the DNS threat detector.
        dns_threat_detector_id: The identifier of the DNS threat detector to update.
    """
    client = network_security_v1alpha1.DnsThreatDetectorServiceClient()
    resource_name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dnsThreatDetectors/{dns_threat_detector_id}"
    )

    dns_threat_detector = network_security_v1alpha1.DnsThreatDetector(
        name=resource_name,
        labels={"env": "updated"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        response = client.update_dns_threat_detector(
            dns_threat_detector=dns_threat_detector,
            update_mask=update_mask,
        )
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"Provider: {response.provider.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update DNS threat detector {dns_threat_detector_id} "
            f"in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_dnsthreatdetectorservice_dnsthreatdetector_update]