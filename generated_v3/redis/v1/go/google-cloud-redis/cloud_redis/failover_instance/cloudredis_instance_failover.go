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

// [START redis_v1_cloudredis_failover_instance]

import (
	"context"
	"fmt"
	"io"

	redis "cloud.google.com/go/redis/apiv1"
	redispb "cloud.google.com/go/redis/apiv1/redispb"
)

// failoverInstance initiates a failover of a standard-tier Cloud Memorystore for Redis instance to its replica.
func failoverInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)
	dataProtectionMode := redispb.FailoverInstanceRequest_LIMITED_DATA_LOSS

	client, err := redis.NewCloudRedisClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudRedisClient: %w", err)
	}
	defer client.Close()

	req := &redispb.FailoverInstanceRequest{
		Name:               name,
		DataProtectionMode: dataProtectionMode,
	}

	op, err := client.FailoverInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("failing over instance %q in location %q of project %q: %w", instanceID, locationID, projectID, err)
	}

	// FailoverInstance is a long-running operation; wait for it to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for failover of instance %q in location %q of project %q: %w", instanceID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Failover completed for instance: %s\n", resp.GetName())
	return nil
}

// [END redis_v1_cloudredis_failover_instance]