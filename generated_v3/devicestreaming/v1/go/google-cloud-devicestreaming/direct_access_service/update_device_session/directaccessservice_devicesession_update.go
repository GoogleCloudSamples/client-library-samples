// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START devicestreaming_v1_directaccessservice_devicesession_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	devicestreaming "cloud.google.com/go/devicestreaming/apiv1"
	"cloud.google.com/go/devicestreaming/apiv1/devicestreamingpb"
	"google.golang.org/protobuf/types/known/durationpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDeviceSession updates the duration of an existing device session.
func updateDeviceSession(ctx context.Context, w io.Writer, projectID string, deviceSessionID string) error {
	deviceSession := &devicestreamingpb.DeviceSession{
		Name: fmt.Sprintf("projects/%s/deviceSessions/%s", projectID, deviceSessionID),
		Expiration: &devicestreamingpb.DeviceSession_Ttl{
			Ttl: durationpb.New(30 * time.Minute),
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"ttl"},
	}

	client, err := devicestreaming.NewDirectAccessClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DirectAccessClient: %w", err)
	}
	defer client.Close()

	req := &devicestreamingpb.UpdateDeviceSessionRequest{
		DeviceSession: deviceSession,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateDeviceSession(ctx, req)
	if err != nil {
		return fmt.Errorf("updating device session %q in project %q: %w", deviceSessionID, projectID, err)
	}

	fmt.Fprintf(w, "Updated device session: %s\n", resp.GetName())
	return nil
}

// [END devicestreaming_v1_directaccessservice_devicesession_update]